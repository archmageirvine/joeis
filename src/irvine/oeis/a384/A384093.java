package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.transform.LinearProductDiagonal;

/**
 * A384093 a(n) = [x^n] Product_{k=1..n} ((1 + k^2*x)/(1 - k^2*x))^n.
 * @author Gregory Morse
 */
public class A384093 extends LinearProductDiagonal {

  /** Construct the sequence. */
  public A384093() {
    super(k -> Z.valueOf(k).square(), n -> n, n -> n);
  }
}
