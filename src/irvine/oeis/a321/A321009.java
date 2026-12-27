package irvine.oeis.a321;

/**
 * A321009 a(1)=2; thereafter a(n) is obtained by applying Eric Angelini's remove-repeated-digits map, x-&gt;A320486(x), to n*a(n-1), stopping when 0 is reached.
 * @author Georg Fischer, Gregory Morse
 */
public class A321009 extends A321008 {

  /** Construct the sequence. */
  public A321009() {
    super(2);
  }
}
