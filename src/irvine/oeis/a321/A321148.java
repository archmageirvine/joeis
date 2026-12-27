package irvine.oeis.a321;

/**
 * A321148 a(1) = 24603, a(n) = n*a(n-1) but products that are not in A010784 are first reduced as in A320486 (see comments); continue until zero is reached.
 * @author Georg Fischer, Gregory Morse
 */
public class A321148 extends A321008 {

  /** Construct the sequence. */
  public A321148() {
    super(24603);
  }
}
