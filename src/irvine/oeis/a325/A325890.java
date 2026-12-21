package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a321.A321296;

/**
 * A325890 Number of colored set partitions of [n] where colors of the elements of subsets are in (weakly) increasing order and exactly two colors are used.
 * @author Gregory Morse
 */
public class A325890 extends AbstractSequence {

  private final A321296 mTable = new A321296();
  private int mN = 1;

  /** Construct the sequence. */
  public A325890() {
    super(2);
  }

  @Override
  public Z next() {
    ++mN;
    return mTable.a(mN, 2);
  }
}
