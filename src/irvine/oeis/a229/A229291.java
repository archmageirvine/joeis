package irvine.oeis.a229;

/**
 * A229291 n is in the sequence if n is prime, (n-1)/5^A112765(n-1) is a squarefree number, A112765(n-1) &lt; 3 and every prime divisor of n-1 is in the sequence.
 * @author Gregory Morse
 */
public class A229291 extends A229290 {

  /** Construct the sequence. */
  public A229291() {
    super(5);
  }
}
