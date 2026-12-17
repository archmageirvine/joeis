package irvine.oeis.a099;

import irvine.oeis.PolynomialFieldSequence;
import irvine.oeis.a000.A000312;
import irvine.oeis.a014.A014505;

/**
 * A099711 Consider the family of multigraphs enriched by the species of endofunctions. Sequence gives number of those multigraphs with n arcs.
 * @author Gregory Morse
 */
public class A099711 extends PolynomialFieldSequence {

  /** Construct the sequence. */
  public A099711() {
    super(0, "[1]", "x,C,1,-,B", 0, 1, 1, 1, egf(new A014505()), egf(new A000312()));
  }
}
