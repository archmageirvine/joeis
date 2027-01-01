package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A094879 Where 1's occur in A094830 (nonprimes that reach a prime in one step under iteration of "x -&gt; x + sum of squares of digits of x").
 * @author Gregory Morse
 */
public class A094879 extends FilterSequence {

  /** Construct the sequence. */
  public A094879() {
    super(1, new A000027(), k -> !k.isProbablePrime() && k.add(Functions.DIGIT_SUM_SQUARES.z(k)).isProbablePrime());
  }
}
