package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a087.A087483;

/**
 * A194068 Inverse permutation to A194067; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194068 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194068() {
    super(1, new A087483(), Mode.INVERSE);
  }
}
