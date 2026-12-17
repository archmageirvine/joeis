package irvine.oeis.a002;

import irvine.oeis.FiniteSequence;

/**
 * A002252 Order of letters on standard U.S. typewriter keyboard.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002252 extends FiniteSequence {

  protected static final String TOP = "QWERTYUIOP";
  protected static final String HOME = "ASDFGHJKL";
  protected static final String BOTTOM = "ZXCVBNM";
  protected static final String KEYS = TOP + HOME + BOTTOM;

  protected A002252(final int[] values) {
    super(1, FINITE, values);
  }

  /** Construct the sequence. */
  public A002252() {
    this(KEYS.chars().map(c -> c - 'A' + 1).toArray());
  }
}
