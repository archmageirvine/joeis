package irvine.oeis.a403;

import irvine.oeis.Combiner;
import irvine.oeis.a034.A034387;

/**
 * A403979 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A403979 extends Combiner {

  /** Construct the sequence. */
  public A403979() {
    super(1, new A403977(), new A034387(), SUBTRACT);
  }
}
