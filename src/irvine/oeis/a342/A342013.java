package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a156.A156552;

/**
 * A342013 Position of the n-th colossally abundant number in A329886, the primorial inflation of Doudna-tree.
 * @author Gregory Morse
 */
public class A342013 extends LambdaSequence {

  /** Construct the sequence. */
  public A342013() {
    this(DirectSequence.create(new A156552()), DirectSequence.forceCreate(1, new A342012()));
  }

  private A342013(final DirectSequence a156552, final DirectSequence a342012) {
    super(1, n -> a156552.a(a342012.a(Z.valueOf(n))));
  }
}
