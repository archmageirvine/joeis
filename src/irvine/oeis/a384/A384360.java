package irvine.oeis.a384;

/**
 * A384360 Expansion of Product_{k&gt;=1} 1/(1 - k*(k+1)*(k+2)/6 * x)^((1/192) * (3/4)^k).
 * @author Gregory Morse
 */
public class A384360 extends A384356 {

  /** Construct the sequence. */
  public A384360() {
    super(3, 3, 27, true);
  }
}
