package irvine.oeis.a086;

import java.util.stream.IntStream;

import irvine.oeis.a002.A002252;

/**
 * A086710 Position on a standard U.S. keyboard where the n-th letter of the alphabet can be found.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086710 extends A002252 {

  /** Construct the sequence. */
  public A086710() {
    super(IntStream.rangeClosed('A', 'Z').map(c -> KEYS.indexOf(c) + 1).toArray());
  }
}
