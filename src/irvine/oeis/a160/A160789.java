package irvine.oeis.a160;

import irvine.oeis.Combiner;
import irvine.oeis.a139.A139250;

/**
 * A160789 Y-toothpick number A160120(n) minus toothpick number A139250(n).
 * @author Gregory Morse
 */
public class A160789 extends Combiner {

  /** Construct the sequence. */
  public A160789() {
    super(new A160120(), new A139250(), SUBTRACT);
  }
}
