package irvine.oeis.a218;

import irvine.lisp.SExpression;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A218776 A014486-codes for the Beanstalk-tree growing one natural number at time, starting from the tree of one internal node (1), with the "lesser numbers to the left hand side" construction.
 * @author Gregory Morse
 */
public class A218776 extends Sequence1 {

  private final Sequence mPaths;
  private SExpression mTree = new SExpression();

  protected A218776(final Sequence paths) {
    mPaths = paths;
  }

  /** Construct the sequence. */
  public A218776() {
    this(new A218615());
  }

  private SExpression insert(final SExpression tree, final Z path, final int k) {
    if (k == path.bitLength() - 1) {
      return SExpression.cons(new SExpression(), new SExpression());
    }
    return path.testBit(k)
      ? SExpression.cons(insert(tree.car(), path, k + 1), tree.cdr())
      : SExpression.cons(tree.car(), insert(tree.cdr(), path, k + 1));
  }

  @Override
  public Z next() {
    mTree = insert(mTree, mPaths.next(), 0);
    return mTree.toZ();
  }
}
