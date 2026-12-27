package irvine.oeis.a342;

import irvine.oeis.a066.A066323;
import irvine.oeis.a339.A339211;

/**
 * A342729 Self numbers in base i-1: numbers not of the form k + A066323(k).
 * @author Gregory Morse
 */
public class A342729 extends A339211 {

  /** Construct the sequence. */
  public A342729() {
    super(new A066323());
  }
}
