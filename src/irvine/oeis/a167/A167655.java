package irvine.oeis.a167;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A167655 Riordan array (1-u,u) where u=x/(1+x+x^2).
 * @author Gregory Morse
 */
public class A167655 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A167655() {
    super("(1+x^2)/(1+x+x^2)", "1/(1+x+x^2)");
  }
}
