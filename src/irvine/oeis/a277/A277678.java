package irvine.oeis.a277;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A277678 Number T(n,k) of binary words of length n containing exactly k (possibly overlapping) occurrences of the subword 11011; triangle T(n,k), n&gt;=0, k=0..max(0,floor((n-2)/3)), read by rows.
 * @author Gregory Morse
 */
public class A277678 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A277678() {
    super(0, 0, 2, n -> Math.max(0, (n - 2) / 3), "", "11011");
  }
}
