package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154458 Signature-permutation of a Catalan bijection induced by wreath recursion a=s(b,c), b=s(c,a), c=(c,c), starting from state a.
 * @author Gregory Morse
 */
public class A154458 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154458() {
    super(0, new A154457(), Z.ZERO);
  }
}
