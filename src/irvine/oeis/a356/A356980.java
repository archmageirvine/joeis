package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356980 Numbers k such that prime(k) can be written using only the digits of k (but they may used multiple times).
 * @author Gregory Morse
 */
public class A356980 extends FilterSequence {

  /** Construct the sequence. */
  public A356980() {
    super(1, new A000027(), k -> {
      final String s = k.toString();
      return Functions.PRIME.z(k).toString().chars().allMatch(d -> s.indexOf(d) >= 0);
    });
  }
}
