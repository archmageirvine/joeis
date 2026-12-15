package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104394
 * @author Gregory Morse
 */
public class A104394 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104394() {
    super(1, new A000332().skip(4), 4);
  }
}
