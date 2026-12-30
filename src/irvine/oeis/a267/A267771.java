package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.RecordPositionSequence;

/**
 * A267771 "Late birds" (a(n) &lt; a(k) for all k &gt; n) in A267760 (last digit of a(n) + first digit of a(n+1) occurs as substring in a(n+1)).
 * @author Gregory Morse
 */
public class A267771 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A267771() {
    super(1, 0, new PermutationInverseSequence(0, new A267760(), Z.ZERO));
  }
}
