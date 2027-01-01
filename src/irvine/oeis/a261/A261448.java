package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A261448 Numbers n &gt;= 100 that are divisible by n mod 100.
 * @author Gregory Morse
 */
public class A261448 extends FilterSequence {

  /** Construct the sequence. */
  public A261448() {
    super(1, new A000027(), k -> {
      final long d = k.mod(100);
      return k.compareTo(Z.valueOf(100)) >= 0 && d != 0 && k.mod(d) == 0;
    });
  }
}
