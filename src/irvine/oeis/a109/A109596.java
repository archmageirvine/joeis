package irvine.oeis.a109;

import irvine.oeis.a072.A072991;
import irvine.util.string.English;

/**
 * A109596 The first 12 numbers in alphabetical order: Eight, Eleven, Five, Four, Nine, One, Seven, Six, Ten, Three, Twelve, Two.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109596 extends A072991 {

  /** Construct the sequence. */
  public A109596() {
    super(1, 1, 12, English.SINGLETON::toText);
  }
}
