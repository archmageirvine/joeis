package irvine.oeis.a181;

/**
 * A181998 G.f. satisfies: x = Sum_{n&gt;=1} 1/A(x)^(4*n) * Product_{k=1..n} (1 - 1/A(x)^k).
 * @author Gregory Morse
 */
public class A181998 extends A181997 {

  /** Construct the sequence. */
  public A181998() {
    super(4, 1);
  }
}
