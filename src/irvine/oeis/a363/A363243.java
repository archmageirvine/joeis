package irvine.oeis.a363;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A363243 Numbers with an equal number of odd and even digits in their primorial-base representation.
 * @author Gregory Morse
 */
public class A363243 extends FilterSequence {

  /** Construct the sequence. */
  public A363243() {
    super(1, new A000027(), n -> {
      final List<Z> d = PrimorialDigits.digits(n);
      return 2 * d.stream().filter(Z::isOdd).count() == d.size();
    });
  }
}
