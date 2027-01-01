package irvine.oeis.a392;

import irvine.oeis.a051.A051037;

/**
 * A392740 5-smooth numbers k = s(i) such that s(i)/s(i+1) sets a record high, where s = A051037.
 * @author Gregory Morse
 */
public class A392740 extends A392739 {

  /** Construct the sequence. */
  public A392740() {
    super(new A051037());
  }
}
