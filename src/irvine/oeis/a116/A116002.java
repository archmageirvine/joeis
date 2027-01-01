package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116002 n*phi(n)*phi(phi(n)) is a square.
 * @author Gregory Morse
 */
public class A116002 extends FilterSequence {

  /** Construct the sequence. */
  public A116002() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      return n.multiply(phi).multiply(Functions.PHI.z(phi)).isSquare();
    });
  }
}
