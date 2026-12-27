package irvine.oeis.a256;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256789 R(k), the minimal alternating squares representation of k, concatenated for k = 0, 1, 2,....
 * @author Gregory Morse
 */
public class A256789 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256789() {
    super(0, new A000290(), true, Statistic.TERMS);
  }
}
