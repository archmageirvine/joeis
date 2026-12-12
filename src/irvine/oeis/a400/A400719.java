package irvine.oeis.a400;

import irvine.oeis.Combiner;
import irvine.oeis.a010.A010846;

/**
 * A400719 allocated for Michael De Vlieger.
 * @author Sean A. Irvine
 */
public class A400719 extends Combiner {

  /** Construct the sequence. */
  public A400719() {
    super(1, new A010846(), new A400536(), SUBTRACT);
  }
}
