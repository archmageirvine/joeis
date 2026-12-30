package irvine.oeis.a322;

import irvine.math.z.Z;

/**
 * A322991 a(n) = A289272(2*A289271(n)).
 * @author Gregory Morse
 */
public class A322991 extends A322990 {

  /** Construct the sequence. */
  public A322991() {
    super(Z::multiply2);
  }
}
