package irvine.oeis.a384;

/**
 * A384357 Expansion of Product_{k&gt;=1} 1/(1 - k*(k+1)*(k+2)/6 * x)^((1/54) * (2/3)^k).
 * @author Gregory Morse
 */
public class A384357 extends A384356 {

  /** Construct the sequence. */
  public A384357() {
    super(3, 2, 8, true);
  }
}
