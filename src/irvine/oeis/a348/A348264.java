package irvine.oeis.a348;

/**
 * A348264 a(n) is the number of iterations that n requires to reach a fixed point under the map x -&gt; A348173(x).
 * @author Gregory Morse
 */
public class A348264 extends A348213 {

  /** Construct the sequence. */
  public A348264() {
    super(new A348173(), false);
  }
}
