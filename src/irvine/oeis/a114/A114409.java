package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a014.A014633;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A114409 Length of all-prime chain of prime[n] + successive even pentagonal numbers.
 * @author Gregory Morse
 */
public class A114409 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A114409() {
    super(2, new A000040().skip(1), p -> {
      final A014633 even = new A014633();
      long count = 0;
      while (p.add(even.next()).isProbablePrime()) {
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
