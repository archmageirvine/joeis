package irvine.oeis.a358;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006093;

/**
 * A358816 Numbers k such that d + k/d is prime for any unitary divisor d of k.
 * @author Gregory Morse
 */
public class A358816 extends FilterSequence {

  /** Construct the sequence. */
  public A358816() {
    super(1, new A006093(), k -> {
      for (final Z d : Jaguar.factor(k).makeUnitary().divisors()) {
        if (d.square().compareTo(k) < 0 && !d.add(k.divide(d)).isProbablePrime()) {
          return false;
        }
      }
      return true;
    });
  }
}
