package irvine.oeis.a384;

/**
 * A384358 Expansion of Product_{k&gt;=1} 1/(1 - k*(k+1)*(k+2)*(k+3)/24 * x)^((1/162) * (2/3)^k).
 * @author Gregory Morse
 */
public class A384358 extends A384356 {

  /** Construct the sequence. */
  public A384358() {
    super(4, 2, 16, true);
  }
}
