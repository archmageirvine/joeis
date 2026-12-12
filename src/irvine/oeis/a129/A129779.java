package irvine.oeis.a129;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A129779 a(1) = 1, a(2) = -1, a(3) = 2; for n &gt; 3, a(n) = -(2*n-5)*a(n-1).
 * @author Gregory Morse
 */
public class A129779 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A129779() {
    super(1, "[[0],[-5,2],[1]]", "[1,-1,2]");
  }
}
