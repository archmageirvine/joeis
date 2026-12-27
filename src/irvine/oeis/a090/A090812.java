package irvine.oeis.a090;

import irvine.oeis.a072.A072991;
import irvine.util.string.French;

/**
 * A090812 Integers from 0 to 16 in French alphabetical order, stopping at 16 because the next contains a hyphen.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A090812 extends A072991 {

  /** Construct the sequence. */
  public A090812() {
    super(0, 0, 16, French.SINGLETON::toText);
  }
}
