package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.RecordSequence;

/**
 * A267772 Indices n of "late birds" (a(n) &lt; a(k) for all k &gt; n) in A267760 (last digit of a(n) + first digit of a(n+1) occurs as substring in a(n+1)).
 * @author Gregory Morse
 */
public class A267772 extends RecordSequence {

  /** Construct the sequence. */
  public A267772() {
    super(1, new PermutationInverseSequence(0, new A267760(), Z.ZERO));
  }
}
