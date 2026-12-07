package irvine.oeis.a158;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000142;
import irvine.oeis.a116.A116485;

/**
 * A158423 Number of permutations of 1..n containing the relative rank sequence { 23145 } at any spacing.
 * @author Gregory Morse
 */
public class A158423 extends Combiner {

  /** Construct the sequence. */
  public A158423() {
    super(5, new A000142().skip(5), new A116485().skip(5), SUBTRACT);
  }
}
