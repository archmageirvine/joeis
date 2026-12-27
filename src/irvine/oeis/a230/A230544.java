package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A230544 Solutions of the equation k'' = tau(k) * k', where k' and k'' are the first and the second arithmetic derivative of k.
 * @author Gregory Morse
 */
public class A230544 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A230544() {
    super(1, k -> {
      final Z d = Functions.ARD.z(k);
      return Functions.ARD.z(d).equals(Functions.SIGMA0.z(k).multiply(d));
    });
  }
}
