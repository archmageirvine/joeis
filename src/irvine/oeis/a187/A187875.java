package irvine.oeis.a187;

import irvine.oeis.a072.A072991;
import irvine.util.string.French;

/**
 * A187875 Numbers from zero to ten, sorted alphabetically by their French name.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A187875 extends A072991 {

  /** Construct the sequence. */
  public A187875() {
    super(1, 0, 10, French.SINGLETON::toText);
  }
}
