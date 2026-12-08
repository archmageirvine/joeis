package irvine.oeis.a354;

import irvine.oeis.a090.A090252;

/**
 * A354790 a(n) is the least positive squarefree number not already used that is coprime to the previous floor(n/2) terms.
 * terms.
 * @author Gregory Morse
 */
public class A354790 extends A090252 {

  /** Construct the sequence. */
  public A354790() {
    super(1, true);
  }
}
