package irvine.oeis.a356;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356794 Odd numbers that have at least one prime factor congruent to 1 (mod 4) and at least one prime factor congruent to 3 (mod 4).
 * @author Gregory Morse
 */
public class A356794 extends FilterSequence {

  /** Construct the sequence. */
  public A356794() {
    super(1, new A000027(), k -> k.isOdd() && Arrays.stream(Jaguar.factor(k).toZArray()).mapToLong(p -> p.mod(4)).distinct().count() == 2);
  }
}
