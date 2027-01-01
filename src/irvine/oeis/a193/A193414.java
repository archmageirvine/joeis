package irvine.oeis.a193;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A193414 Numbers m such that written in base 2 the structure of digits represents a valley.
 * @author Gregory Morse
 */
public class A193414 extends FilterSequence {

  /** Construct the sequence. */
  public A193414() {
    super(1, new A000027(), k -> {
      final int changes = k.xor(k.divide2()).bitCount();
      return changes == 1 || changes == 3;
    });
  }
}
