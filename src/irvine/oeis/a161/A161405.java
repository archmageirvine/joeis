package irvine.oeis.a161;

import irvine.oeis.a029.A029722;
import irvine.util.string.Spanish;

/**
 * A161405 Smallest nonnegative integer containing the n-th letter of the alphabet (in Spanish), or -1 if no such number exists.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A161405 extends A029722 {

  /** Construct the sequence. */
  public A161405() {
    super(Spanish.SINGLETON::toText, 0, "abcdefghijklmn\u00f1opqrstuvwxyz", "mil", "millon", "mil millones", "billon", "mil billones", "trillon", "mil trillones", "cuatrillon", "mil cuatrillones", "quintillon", "mil quintillones", "sextillon", "mil sextillones", "septillon");
  }
}
