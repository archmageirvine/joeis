package irvine.oeis.a358;

import irvine.oeis.a356.A356784;

/**
 * A358503 Positions inventory sequence: for stage k &gt;= 2 we record where all the numbers from the two previous stages have appeared, starting with a(0) = 0, a(1) = 0.
 * @author Gregory Morse
 */
public class A358503 extends A356784 {

  private int mFirst = 0;
  private int mSecond = 1;

  /** Construct the sequence. */
  public A358503() {
    super(0, 0, 0);
  }

  @Override
  protected int firstIndex(final int size) {
    final int start = mFirst;
    mFirst = mSecond;
    mSecond = size;
    return start;
  }
}
