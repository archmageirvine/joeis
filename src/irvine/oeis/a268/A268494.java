package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.RecordSequence;

/**
 * A268494 Indices n of "late birds" (a(n)&lt;a(k) for all k&gt;n) in A268630 (= a(n)^2+a(n+1) is prime).
 * @author Gregory Morse
 */
public class A268494 extends RecordSequence {

  /** Construct the sequence. */
  public A268494() {
    super(0, new PermutationInverseSequence(0, new A268630(), Z.ZERO));
  }
}
