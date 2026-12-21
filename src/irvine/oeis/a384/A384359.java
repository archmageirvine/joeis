package irvine.oeis.a384;

/**
 * A384359 Expansion of Product_{k&gt;=1} 1/(1 - k*(k+1)/2 * x)^((1/48) * (3/4)^k).
 * @author Gregory Morse
 */
public class A384359 extends A384356 {

  /** Construct the sequence. */
  public A384359() {
    super(2, 3, 9, true);
  }
}
