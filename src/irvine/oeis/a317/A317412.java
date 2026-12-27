package irvine.oeis.a317;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A317412 Practical numbers (A005153) that are not numbers whose divisors increase by a factor of 2 or less (A174973).
 * @author Gregory Morse
 */
public class A317412 extends FilterSequence {

  /** Construct the sequence. */
  public A317412() {
    super(1, new A005153(), n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = 1; k < d.length; ++k) {
        if (d[k].compareTo(d[k - 1].multiply2()) > 0) {
          return true;
        }
      }
      return false;
    });
  }
}
