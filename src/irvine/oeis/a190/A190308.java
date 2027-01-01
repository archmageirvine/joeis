package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A190308 Numbers k such that tau(4k-1) = tau(4k+1) = tau(6k-1) = tau(6k+1) where tau(k) = A000005(k).
 * @author Gregory Morse
 */
public class A190308 extends FilterSequence {

  /** Construct the sequence. */
  public A190308() {
    super(1, new A000027(), n -> {
      final Z x = n.multiply(4);
      final Z y = n.multiply(6);
      final Z d = Functions.SIGMA0.z(x.subtract(1));
      return d.equals(Functions.SIGMA0.z(x.add(1))) && d.equals(Functions.SIGMA0.z(y.subtract(1))) && d.equals(Functions.SIGMA0.z(y.add(1)));
    });
  }
}
