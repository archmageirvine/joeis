package irvine.oeis.a257;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.util.string.English;

/**
 * A257043 Integers with the same first and last letter in their English name.
 * @author Gregory Morse
 */
public class A257043 extends FilterSequence {

  /** Construct the sequence. */
  public A257043() {
    super(1, new A001477(), k -> {
      final String name = English.SINGLETON.toRawText(k.intValueExact());
      return name.charAt(0) == name.charAt(name.length() - 1);
    });
  }
}
