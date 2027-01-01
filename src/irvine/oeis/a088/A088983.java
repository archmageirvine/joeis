package irvine.oeis.a088;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A088983 Numbers k such that each of the 6 consecutive numbers k through k+5 has exactly two distinct prime factors.
 * @author Gregory Morse
 */
public class A088983 extends FilterSequence {

  /** Construct the sequence. */
  public A088983() {
    super(1, new A000027(), k -> IntStream.range(0, 6).allMatch(j -> Functions.OMEGA.i(k.add(j)) == 2));
  }
}
