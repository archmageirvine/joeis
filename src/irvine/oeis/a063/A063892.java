package irvine.oeis.a063;

import irvine.oeis.a046.A046700;

/**
 * A063892 a(1) = a(2) = a(3) = 1, a(n) = a(n-a(n-2))+a(n-a(n-3)) for n&gt;3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063892 extends A046700 {

  /** Construct the sequence. */
  public A063892() {
    super(2);
  }
}
