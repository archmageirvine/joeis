package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A272528 Numbers n such that the arithmetic derivative of the totient(n) is equal to the cototient(n).
 * @author Gregory Morse
 */
public class A272528 extends FilterSequence {

  /** Construct the sequence. */
  public A272528() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      return Functions.ARD.z(phi).equals(n.subtract(phi));
    });
  }
}
