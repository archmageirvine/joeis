package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173288 Either n^2+n+{1,9} is prime.
 * @author Gregory Morse
 */
public class A173288 extends FilterSequence {

  /** Construct the sequence. */
  public A173288() {
    super(1, new A000027(), k -> {
      final Z m = k.square().add(k);
      return m.add(1).isProbablePrime() != m.add(9).isProbablePrime();
    });
  }
}
