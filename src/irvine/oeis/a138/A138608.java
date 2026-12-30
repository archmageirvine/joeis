package irvine.oeis.a138;

import irvine.oeis.a000.A000045;
import irvine.oeis.a008.A008585;
import irvine.oeis.a016.A016777;
import irvine.oeis.a016.A016789;

/**
 * A138608 List first F(1) numbers from A016777, then first F(2) numbers from A016789, then the first F(3) numbers from A008585 (starting from 3), then the next F(4) numbers from A016777, then the next F(5) numbers from A016789, then the next F(6) numbers from A008585, etc, where F(n) = A000045(n), the n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A138608 extends A138607 {

  /** Construct the sequence. */
  public A138608() {
    super(new A000045().skip(), new A016777(), new A016789(), new A008585().skip());
  }
}
