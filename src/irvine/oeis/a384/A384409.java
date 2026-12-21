package irvine.oeis.a384;

/**
 * A384409 Expansion of Product_{k&gt;=1} 1/(1 - k^4 * x)^((1/3) * (1/2)^(k+1)).
 * @author Gregory Morse
 */
public class A384409 extends A384356 {

  /** Construct the sequence. */
  public A384409() {
    super(4, 1, 3, false);
  }
}
