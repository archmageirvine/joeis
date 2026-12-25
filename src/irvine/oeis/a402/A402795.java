package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a402.A402789;

/**
 * A402795 Number of mutually visible pairs of buildings in the lexicographically earliest n-building skyline (row n of A402788) where each building of height h sees exactly h other buildings in total to its left and right.
 * @author Roman Anishchenko
 */
public class A402795 extends Sequence1 {

  private final A402789 mSeq = new A402789();

  /** Construct the sequence. */
  public A402795() {
    mSeq.next();
  }

  @Override
  public Z next() {
    return mSeq.next().divide2();
  }
}
