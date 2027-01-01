package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103671 Smallest m such that the binary representation of n! does not contain m!.
 * @author Gregory Morse
 */
public class A103671 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103671() {
    super(6, new A000142().skip(6), n -> {
      final String s = n.toString(2);
      final A000142 f = new A000142();
      long k = 0;
      while (s.contains(f.next().toString(2))) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
