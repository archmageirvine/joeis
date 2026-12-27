package irvine.oeis.a336;

/**
 * A336608 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = exp(-x) / BesselJ(0,2*sqrt(x)).
 * @author Gregory Morse
 */
public class A336608 extends A336606 {

  /** Construct the sequence. */
  public A336608() {
    super(false);
  }
}
