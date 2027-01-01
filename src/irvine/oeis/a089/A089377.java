package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A089377 Numbers whose product of digits +1 and -1 gives twin prime pairs.
 * @author Gregory Morse
 */
public class A089377 extends FilterSequence {

  /** Construct the sequence. */
  public A089377() {
    super(1, new A000027(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return p.subtract(1).isProbablePrime() && p.add(1).isProbablePrime();
    });
  }
}
