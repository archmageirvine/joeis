package irvine.oeis.a243;

import irvine.oeis.Combiner;
import irvine.oeis.a127.A127301;

/**
 * A243492 Difference A243491(n) - A127301(n).
 * @author Gregory Morse
 */
public class A243492 extends Combiner {

  /** Construct the sequence. */
  public A243492() {
    super(0, new A243491(), new A127301(), SUBTRACT);
  }
}
